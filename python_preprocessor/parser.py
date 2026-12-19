import csv
from pathlib import Path
from validator import validate_row

BASE_DIR = Path(__file__).resolve().parent.parent
DATA_DIR = BASE_DIR / "data"

INPUT_FILE = DATA_DIR / "raw_submissions.csv"
VALID_OUTPUT_FILE = DATA_DIR / "validated_requests.txt"
ERROR_LOG_FILE = DATA_DIR / "error_log.txt"


def process_submissions(
    input_path: Path = INPUT_FILE,
    valid_path: Path = VALID_OUTPUT_FILE,
    error_path: Path = ERROR_LOG_FILE,
) -> None:
    seen_requests: set[tuple[str, str]] = set()
    valid_count = 0
    error_count = 0
    request_counter = 1

    try:
        DATA_DIR.mkdir(parents=True, exist_ok=True)

        with (
            open(input_path, mode="r", encoding="utf-8", newline="") as infile,
            open(valid_path, mode="w", encoding="utf-8") as valid_file,
            open(error_path, mode="w", encoding="utf-8") as error_file,
        ):
            reader = csv.reader(infile)

            header = next(reader, None)
            if header is None:
                print("Input file is empty. Nothing to process.")
                return

            for line_num, row in enumerate(reader, start=2):
                if not row:
                    continue

                is_valid, result = validate_row(row, seen_requests)

                if is_valid:
                    request_id = f"REQ-{request_counter:03d}"
                    request_counter += 1

                    formatted_line = "|".join([request_id] + result)
                    valid_file.write(formatted_line + "\n")
                    valid_count += 1
                else:
                    raw_text = ",".join(row)
                    error_file.write(f"Line {line_num} | {result} | {raw_text}\n")
                    error_count += 1

        total = valid_count + error_count
        print("=== Preprocessing Complete ===")
        print(f"Total rows processed : {total}")
        print(f"Valid requests saved : {valid_count} -> {valid_path}")
        print(f"Rejected rows logged : {error_count} -> {error_path}")

    except FileNotFoundError:
        print(f"Error: Could not find input file at '{input_path}'.")
        print("Make sure 'raw_submissions.csv' is saved inside the 'data/' folder.")
    except Exception as exc:
        print(f"Unexpected error while processing submissions: {exc}")


if __name__ == "__main__":
    process_submissions()
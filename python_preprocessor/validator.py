VALID_TYPES = {"TICKET", "SWAP", "EVENT"}

VALID_VENUES = {"TV_ROOM_A", "STUDY_HALL", "COURTYARD"}

VALID_ROOMS = {
    f"U1-{floor}{room:02d}"
    for floor in range(1, 5)
    for room in range(1, 21)
}

ALL_VALID_LOCATIONS = VALID_ROOMS | VALID_VENUES

TRUTHY_VALUES = {"yes", "y", "true", "1"}
FALSY_VALUES = {"no", "n", "false", "0"}


def clean_text(value: str, to_upper: bool = False) -> str:
    cleaned = value.strip()
    return cleaned.upper() if to_upper else cleaned


def normalize_boolean(value: str) -> str | None:
    normalized = value.strip().lower()
    if normalized in TRUTHY_VALUES:
        return "true"
    if normalized in FALSY_VALUES:
        return "false"
    return None


def is_valid_student_number(student_number: str) -> bool:
    cleaned = clean_text(student_number)
    return cleaned.isdigit() and len(cleaned) == 7


def is_valid_location(location: str) -> bool:
    cleaned = clean_text(location, to_upper=True)
    return cleaned in ALL_VALID_LOCATIONS

def validate_row(row: list[str], seen_requests: set[tuple[str, str]]) -> tuple[bool, list[str] | str]:

    if len(row) != 7:
        return False, f"Expected 7 columns, got {len(row)}"

    timestamp = clean_text(row[0])
    student_number = clean_text(row[1])
    request_type = clean_text(row[2], to_upper=True)
    room_or_venue = clean_text(row[3], to_upper=True)
    detail_1 = clean_text(row[4])
    detail_2 = clean_text(row[5])
    detail_3 = clean_text(row[6])

    if not all([timestamp, student_number, request_type, room_or_venue, detail_1, detail_2, detail_3]):
        return False, "One or more required fields are empty"

    if not is_valid_student_number(student_number):
        return False, f"Invalid student number '{student_number}'"

    if request_type not in VALID_TYPES:
        return False, f"Invalid request type '{request_type}'"

    if not is_valid_location(room_or_venue):
        return False, f"Invalid room or venue '{room_or_venue}'"
    request_key = (student_number, request_type)
    if request_key in seen_requests:
        return False, f"Duplicate {request_type} request for student {student_number}"

    if request_type == "TICKET":
        detail_1 = detail_1.upper()
        bool_val = normalize_boolean(detail_2)
        if bool_val is None:
            return False, f"Invalid hazard flag '{detail_2}'"
        detail_2 = bool_val

    elif request_type == "SWAP":
        detail_1 = detail_1.upper()
        if not is_valid_location(detail_1):
            return False, f"Invalid target room '{detail_1}'"
        bool_val = normalize_boolean(detail_2)
        if bool_val is None:
            return False, f"Invalid medical flag '{detail_2}'"
        detail_2 = bool_val

    elif request_type == "EVENT":
        try:
            attendance = int(detail_2)
            if attendance <= 0:
                return False, f"Attendance must be positive, got {attendance}"
            detail_2 = str(attendance)
        except ValueError:
            return False, f"Invalid expected attendance '{detail_2}'"

    seen_requests.add(request_key)

    cleaned_row = [
        timestamp,
        student_number,
        request_type,
        room_or_venue,
        detail_1,
        detail_2,
        detail_3,
    ]
    return True, cleaned_row


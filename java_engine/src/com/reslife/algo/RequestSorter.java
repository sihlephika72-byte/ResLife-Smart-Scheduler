package com.reslife.algo;

import com.reslife.ds.CustomLinkedList;
import com.reslife.model.ResidentRequest;

public class RequestSorter {
    private long primitiveOps = 0;

    public long getPrimitiveOps() {
        return primitiveOps;
    }

    public void resetOps() {
        primitiveOps = 0;
    }

    public void insertionSort(CustomLinkedList<ResidentRequest> list) {
        resetOps();
        ResidentRequest[] arr = toTypedArray(list);
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            ResidentRequest key = arr[i];
            int j = i - 1;

            while (j >= 0 && compareRequests(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                primitiveOps++;
                j--;
            }
            arr[j + 1] = key;
            primitiveOps++;
        }

        list.replaceWithArray(arr);
    }

    public void mergeSort(CustomLinkedList<ResidentRequest> list) {
        resetOps();
        ResidentRequest[] arr = toTypedArray(list);
        if (arr.length > 1) {
            mergeSortHelper(arr, 0, arr.length - 1);
        }
        list.replaceWithArray(arr);
    }

    private void mergeSortHelper(ResidentRequest[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortHelper(arr, left, mid);
            mergeSortHelper(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(ResidentRequest[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        ResidentRequest[] leftArr = new ResidentRequest[n1];
        ResidentRequest[] rightArr = new ResidentRequest[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
            primitiveOps++;
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
            primitiveOps++;
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (compareRequests(leftArr[i], rightArr[j]) <= 0) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
            primitiveOps++;
        }

        while (i < n1) {
            arr[k++] = leftArr[i++];
            primitiveOps++;
        }
        while (j < n2) {
            arr[k++] = rightArr[j++];
            primitiveOps++;
        }
    }

    private int compareRequests(ResidentRequest a, ResidentRequest b) {
        primitiveOps++;
        return a.compareTo(b);
    }

    private ResidentRequest[] toTypedArray(CustomLinkedList<ResidentRequest> list) {
        Object[] raw = list.toArray();
        ResidentRequest[] typed = new ResidentRequest[raw.length];
        for (int i = 0; i < raw.length; i++) {
            typed[i] = (ResidentRequest) raw[i];
        }
        return typed;
    }
}
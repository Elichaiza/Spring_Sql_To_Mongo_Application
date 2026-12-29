package com.example.transfer.service;

/** How many records one transfer read, and what happened to them in MongoDB. */
public record TransferResult(int read, int created, int updated) {
}

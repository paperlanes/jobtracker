package com.diksha.jobtracker.dto;

import com.diksha.jobtracker.entity.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(@NotNull ApplicationStatus status) {
}

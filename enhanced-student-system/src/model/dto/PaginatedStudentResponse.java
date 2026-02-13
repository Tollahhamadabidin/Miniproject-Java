package model.dto;

import java.util.List;


public record PaginatedStudentResponse(
        List<StudentResponseDto> students,
        int currentPage,
        int pageSize,
        int totalRecords,
        int totalPages,
        boolean hasNext,
        boolean hasPrevious
) {
    public static PaginatedStudentResponse of(
            List<StudentResponseDto> students,
            int offset,
            int limit,
            int totalRecords
    ) {
        int currentPage = (offset / limit) + 1;
        int totalPages = (int) Math.ceil((double) totalRecords / limit);
        boolean hasNext = (offset + limit) < totalRecords;
        boolean hasPrevious = offset > 0;

        return new PaginatedStudentResponse(
                students,
                currentPage,
                limit,
                totalRecords,
                totalPages,
                hasNext,
                hasPrevious
        );
    }
}

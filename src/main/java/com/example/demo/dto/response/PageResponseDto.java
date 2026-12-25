    package com.example.demo.dto.response;

    import lombok.AccessLevel;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;
    import lombok.experimental.FieldDefaults;

    import java.util.List;

    @Data
    @AllArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public class PageResponseDto<A> {
        List<A> elements;
        int number;
        int size;
        long totalElement;
        int totalPages;
        boolean last;
    }

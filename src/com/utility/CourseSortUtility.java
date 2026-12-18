package com.utility;

import com.dto.CourseDto;
import  java.util.Comparator;

public class CourseSortUtility implements Comparator<CourseDto> {
    @Override
    public int compare(CourseDto c1, CourseDto c2) {
        double fee1 = c1.fee();
        double fee2 = c2.fee();
        if (fee1 < fee2) { // 300 400
            // do nothing
            return -1;
        }
        if (fee1 > fee2) { // 400 300
            // swap : for auto-awap return any positive
            return 1;
        }
        return 0; // do thing they are equal
    }
}

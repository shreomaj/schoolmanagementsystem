package com.stdmanagment.school.schedular;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.stdmanagment.school.entity.Enrollment;
import com.stdmanagment.school.repository.EnrollmentRepository;

@Component
public class EnrollmentReminderScheduler {

	private final EnrollmentRepository enrollmentRepository;

    public EnrollmentReminderScheduler(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }
    @Scheduled(cron = "0 0 9 * * ?")
    public void checkPendingEnrollments() {
        LocalDate oneWeekAgo = LocalDate.now().minusDays(7);
        List<Enrollment> oldEnrollments = enrollmentRepository.findByEnrolledOnBefore(oneWeekAgo);

        if (oldEnrollments.isEmpty()) {
            System.out.println("No pending enrollments found.");
            return;
        }

        for (Enrollment enrollment : oldEnrollments) {
            String studentName = enrollment.getStudent().getFirstName() + " " + enrollment.getStudent().getLastName();
            String courseName = enrollment.getCourse().getTitle();
            System.out.println("🔔 Reminder: Student " + studentName +
                    " enrolled in course " + courseName +
                    " more than 7 days ago. Send reminder to complete actions.");
        }
    }
}

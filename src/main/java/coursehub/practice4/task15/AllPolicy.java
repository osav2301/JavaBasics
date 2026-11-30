package coursehub.practice4.task15;

public record AllPolicy(java.util.List<EnrollmentPolicy> policies) implements EnrollmentPolicy {
    public EnrollmentResult check()
    {
        for (EnrollmentPolicy p : policies) {
            EnrollmentResult r = p.check();
            if (!(r instanceof EnrollmentResult.Accepted))
                return r;
        }
        return new EnrollmentResult.Accepted();
    }
}

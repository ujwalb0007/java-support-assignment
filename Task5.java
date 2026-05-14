import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class Task5 {

    private static final Logger log = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {



        try {
            if (doc == null) {

                log.warn("validate called with null document");

                return ValidationResult.invalid("Document is null");
            }

            String content = doc.extractContent();
            if (content == null || content.isEmpty()) {

                log.warn("Document {} has empty content", doc.getId());

                return ValidationResult.invalid("Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {

            log.error("Unexpected error during document validation", e);
            return ValidationResult.invalid("Unexpected validation error: " + e.getMessage());
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                log.error("Failed to validate document {}: {}",
                        doc != null ? doc.getId() : "null", e.getMessage(), e);
            }
        }
    }


    static class Document {
        public String extractContent() { return ""; }
        public String getId()          { return "unknown"; }
    }

    static class ValidationResult {
        private final boolean valid;
        private final String reason;

        private ValidationResult(boolean valid, String reason) {
            this.valid  = valid;
            this.reason = reason;
        }

        public boolean isValid() { return valid; }
        public String  getReason() { return reason; }

        /** Factory for an invalid sentinel — never null. */
        public static ValidationResult invalid(String reason) {
            return new ValidationResult(false, reason);
        }
    }

    private ValidationResult runValidationRules(String content) {

        return new ValidationResult(true, null);
    }

    private void saveResult(ValidationResult r) {

    }
}

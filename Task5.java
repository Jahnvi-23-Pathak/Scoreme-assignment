import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class Task5 {

    private static final Logger logger = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            // Use specific exception for expected validation failures
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {
            // Avoid stack trace spam for expected errors
            logger.warn("Validation failed: {}", e.getMessage());

            // Return safe object instead of null
            return new ValidationResult(false);

        } catch (Exception e) {
            // FIX: Proper logging for unexpected errors
            logger.error("Unexpected error during validation", e);

            return new ValidationResult(false);
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // Prevent NullPointerException
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: Do not swallow exceptions silently
                logger.error("Error processing document in batch", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return new ValidationResult(true); 
      // existing logic assumed
    }

    private void saveResult(ValidationResult r) {
        // existing logic
    }
}

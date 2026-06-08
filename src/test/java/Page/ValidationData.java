package Page;

public class ValidationData {
    private String dataValue;
    private String className;
    private String dataset;
    private String validationMessage;

    public ValidationData(String dataValue, String className, String dataset, String validationMessage) {
        this.dataValue = dataValue;
        this.className = className;
        this.dataset = dataset;
        this.validationMessage = validationMessage;
    }

    public String getDataValue() {
        return dataValue;
    }

    public String getClassName() {
        return className;
    }

    public String getDataset() {
        return dataset;
    }

    public String getValidationMessage() {
        return validationMessage;
    }
}

package Utils.Entity;

public class LookUpRule {
	private String materialtype;
	private String baseUnit;
	private String volumeUnit;
	private String volume;
	private String automationNumber;
	private String recordNumber;
	
	public String getRecordNumber() {
		return recordNumber;
	}

	public void setRecordNumber(String recordNumber) {
		this.recordNumber = recordNumber;
	}

	public String getAutomationNumber() {
		return automationNumber;
	}

	public void setAutomationNumber(String automationNumber) {
		this.automationNumber = automationNumber;
	}

	public String getVolume() {
		return volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}

	public String getVolumeUnit() {
		return volumeUnit;
	}

	public void setVolumeUnit(String volumeUnit) {
		this.volumeUnit = volumeUnit;
	}

	public String getBaseUnit() {
		return baseUnit;
	}

	public void setBaseUnit(String baseUnit) {
		this.baseUnit = baseUnit;
	}

	public String getMaterialtype() {
		return materialtype;
	}

	public void setMaterialtype(String materialtype) {
		this.materialtype = materialtype;
	}
	
}

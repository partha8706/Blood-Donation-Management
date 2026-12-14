
package model;

public class BloodRequest {

    private String requesterName;
    private String bloodGroup;
    private String phone;
    private String city;

    public BloodRequest(String requesterName,
                        String bloodGroup,
                        String phone,
                        String city) {

        this.requesterName = requesterName;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.city = city;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }
}

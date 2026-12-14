
package service;

import java.util.ArrayList;
import model.Donor;
import model.BloodRequest;

public class BloodDonationService {

    private ArrayList<Donor> donors = new ArrayList<>();
    private ArrayList<BloodRequest> requests = new ArrayList<>();

    // Add donor
    public boolean addDonor(Donor donor) {

        if (searchDonor(donor.getDonorId()) != null) {
            return false;
        }

        donors.add(donor);
        return true;
    }

    // Get all donors
    public ArrayList<Donor> getAllDonors() {
        return new ArrayList<>(donors);
    }

    // Search donor by ID
    public Donor searchDonor(String id) {

        for (Donor d : donors) {

            if (d.getDonorId().equalsIgnoreCase(id)) {
                return d;
            }
        }

        return null;
    }

    // Search donors by blood group
    public ArrayList<Donor> searchByBloodGroup(String group) {

        ArrayList<Donor> result = new ArrayList<>();

        for (Donor d : donors) {

            if (d.getBloodGroup().equalsIgnoreCase(group)) {
                result.add(d);
            }
        }

        return result;
    }

    // Update donor
    public boolean updateDonor(String id, String name,
            int age, String phone, String email,
            String bloodGroup, String city) {

        Donor d = searchDonor(id);

        if (d != null) {

            d.setName(name);
            d.setAge(age);
            d.setPhone(phone);
            d.setEmail(email);
            d.setBloodGroup(bloodGroup);
            d.setCity(city);

            return true;
        }

        return false;
    }

    // Delete donor
    public boolean deleteDonor(String id) {

        Donor d = searchDonor(id);

        if (d != null) {
            donors.remove(d);
            return true;
        }

        return false;
    }

    // Add blood request
    public void addRequest(BloodRequest request) {
        requests.add(request);
    }

    // Get all blood requests
    public ArrayList<BloodRequest> getAllRequests() {
        return new ArrayList<>(requests);
    }
}

package com.rephaelluke.lab3.item1_profile;
import android.os.Parcel;
import android.os.Parcelable;
public class UserProfile implements Parcelable {

    private String fullName;
    private String email;
    private String bio;

    public UserProfile(String fullName, String email, String bio) {
        this.fullName = fullName;
        this.email = email;
        this.bio = bio;
    }

    protected UserProfile(Parcel in) {
        fullName = in.readString();
        email = in.readString();
        bio = in.readString();
    }

    public static final Creator<UserProfile> CREATOR = new Creator<UserProfile>() {
        @Override
        public UserProfile createFromParcel(Parcel in) {
            return new UserProfile(in);
        }

        @Override
        public UserProfile[] newArray(int size) {
            return new UserProfile[size];
        }
    };

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(fullName);
        dest.writeString(email);
        dest.writeString(bio);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    // Getters
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getBio() { return bio; }
}
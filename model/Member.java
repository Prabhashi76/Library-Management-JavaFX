package org.example.librarymanagmentui.model;

public class Member {
    private final String memberId;
    private final String fullName;
    private final String email;
    private final String phone;
    private final String membershipType;

    public Member(String memberId, String fullName, String email, String phone, String membershipType) {
        this.memberId = memberId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.membershipType = membershipType;
    }

    public String getMemberId() { return memberId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getMembershipType() { return membershipType; }
}
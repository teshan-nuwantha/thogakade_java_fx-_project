package model;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class CustomerDetails {

    private String customerId;
    private String name;
    private  String email;
    private String phone;
    private String address;




}

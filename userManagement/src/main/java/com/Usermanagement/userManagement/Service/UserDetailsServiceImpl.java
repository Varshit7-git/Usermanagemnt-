//package com.Usermanagement.userManagement.Service;
//
//import com.Usermanagement.userManagement.Entity.Userauth;
//import com.Usermanagement.userManagement.Repository.Userauthrepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserDetailsServiceImpl implements UserDetailsService {
//
//    @Autowired
//    private Userauthrepo uspl; // Aapka Userauth repository
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        // DB se Userauth nikalna
//        Userauth user = uspl.findByUsername(username);
//
//        if (user == null) {
//            throw new UsernameNotFoundException("User not found: " + username);
//        }
//
//        // Spring Security ke building block mein data bharna
//        return org.springframework.security.core.userdetails.User.builder()
//                .username(user.getUsername()) // DB wala username
//                .password(user.getPasword())  // DB wala encrypted password
//                // Default role
//                .build();
//    }
//}


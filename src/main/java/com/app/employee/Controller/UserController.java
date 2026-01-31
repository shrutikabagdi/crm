//1. Print 1 to n using recusion
//2. Print n to 1 using recursion
//3.Sum of array element using recursion
    package com.app.employee.Controller;

    import com.app.employee.model.User;
    import com.app.employee.service.CustomUserDetailsService;
    import lombok.Getter;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.access.prepost.PreAuthorize;
    import org.springframework.security.core.userdetails.UserDetailsService;
    import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class UserController {

    @Autowired
    private  CustomUserDetailsService customUserDetailsService;

    @GetMapping("user")
    public String home() {
        return "User logged in";
    }

    @GetMapping("admin")
    public String login() {
        return "User logged in";
    }

    @PostMapping("user/register")
    public User register(@RequestBody User user) {
        return customUserDetailsService.register(user);
    }
}


















//    package com.app.employee.Controller;
//
//    import com.app.employee.model.User;
//    import com.app.employee.service.CustomUserDetailsService;
//    import lombok.Getter;
//    import org.springframework.beans.factory.annotation.Autowired;
//    import org.springframework.http.ResponseEntity;
//    import org.springframework.security.access.prepost.PreAuthorize;
//    import org.springframework.security.core.userdetails.UserDetailsService;
//    import org.springframework.web.bind.annotation.*;
//
//    @RestController
//    @RequestMapping("/admin")
//    public class UserController {
//
//        @Autowired
//        private CustomUserDetailsService customUserDetailsService;
//
//        @GetMapping
//        public String userSecurity() {
//            return "User Logged in Successfully";
//        }
//
//        @PreAuthorize("hasAnyRole('USER','ADMIN')")
//        @GetMapping("/employee/about")
//        public String about() {
//            return "About public page";
//        }
//
//        @PostMapping("/admin/register")
//        public User createUser(@RequestBody User user) {
//            return customUserDetailsService.createUser(user);
//        }
//
//        @GetMapping("/admin")
//        public ResponseEntity<String> login() {
//            return ResponseEntity.ok("Login Successfully.");
//        }
//    }















    //@RestController
    //@RequestMapping("/")
    //public class UserController {
    //    @Autowired
    //    private CustomUserDetailsService customUserDetailsService;
    //    @GetMapping
    //    public String userSecurity(){
    //
    ////        return "User logged in...";
    //        return "<!DOCTYPE html>\n" +
    //            "<html>\n" +
    //                "<body>\n" +
    //                    "\n" +
    //                    "<h1> My First Heading</h1>\n" +
    //                    "<p>Paragraph</p>\n" +
    //                            "\n" +
    //                "</body>\n" +
    //                "</html>";
    //    }
    //    @PostMapping("/register")
    //    public User createUser(@RequestBody User user){
    //        return user;
    //    }
    //
    //}

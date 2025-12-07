package com.soft.demo.onlinejavaclassjavafxproject.security;

public class SessionManager {

        private static SessionManager session;
        private static String LoggedInUser;

        private SessionManager(){}

        public static SessionManager getSession(){
            if(session == null){
                session = new SessionManager();
            }
            return session;
        }

        public static void setLoggedInUser(String loggedIn){
            LoggedInUser = loggedIn;
        }

        public static String getLoggedInUser(){
            return LoggedInUser;
        }

}

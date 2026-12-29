package multithreading;
class userProfile{
    String userName;
    String profilePicture;
    Object nameLock=new Object();
    Object pictureLock=new Object();
    public void updateUserName(String newName)
    {

        synchronized (nameLock) {
            try{
                System.out.println("updating user Name...");
                Thread.sleep(5000);

            }catch(InterruptedException e)
            {
                System.out.println(e.getMessage());
            }
            userName = newName;
            System.out.println("username updated to "+userName);
        }

    }

    public void updateUserProfile(String newProfile)
    {

        synchronized (pictureLock) {
            try {
            System.out.println("updating use Profile.....");
            Thread.sleep(5000);
        }catch(InterruptedException e)
        {
            System.out.println(e.getMessage());
        }
            profilePicture = newProfile;
            System.out.println("Profile picture updated to "+profilePicture);
        }
    }
    public void displayProfile()
    {
        System.out.println("new profile is "+userName+" "+profilePicture);
    }



}




public class ProfileSystem {
    public static void main(String[] args)
    {
        userProfile user1=new userProfile();
        Runnable task1=()->user1.updateUserName("yumna");
        Runnable task3=()->user1.updateUserName("yusra");
        Runnable task2=()->user1.updateUserProfile("yumna.jpg");
        Thread thread1=new Thread(task1);
        Thread thread2=new Thread(task2);
        Thread thread3=new Thread(task3);
        thread1.start();
        thread2.start();
        thread3.start();
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        }catch (InterruptedException e)
        {
            System.out.println(e.getMessage());
        }

        user1.displayProfile();






    }


}

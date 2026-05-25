package Model.User;



public interface InterfaceDAOUser {
    public void register(ModelUser user);
    public ModelUser login(String username, String password); 
    public ModelUser getUserById(int id);
    public boolean updateProfile(ModelUser user);
}
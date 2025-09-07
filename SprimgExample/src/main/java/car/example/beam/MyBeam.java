package car.example.beam;

public class MyBeam {
    private  String message;
    private  String carObject;

    public String getCarObject() {
        return carObject;
    }

    public void setCarObject(String carObject) {
        this.carObject = carObject;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void showMessage(){
        System.out.println("Message : " + message);
    }

    @Override
    public String toString() {
        return "MyBeam{" +
                "message='" + message + '\'' +
                '}';
    }
}

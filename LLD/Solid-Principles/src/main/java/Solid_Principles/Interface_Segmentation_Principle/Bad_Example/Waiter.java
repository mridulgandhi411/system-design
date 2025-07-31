package Solid_Principles.Interface_Segmentation_Principle.Bad_Example;

public class Waiter implements RestrauntEmployee{
    @Override
    public void takeOrder() {
        System.out.println("Order Taken");
    }

    @Override
    public void washDishes() {
        //Unnecessarily waiter has to implement this. Violation of Interface Segmentation Principle
        throw new AssertionError("Im a waiter, Not here to wash dishes.");
    }

    @Override
    public void serveFood() {
        System.out.println("Food Served");
    }

    @Override
    public void generateInvoice() {
        //Unneccesary
    }

    @Override
    public void cookFood() {

    }
}

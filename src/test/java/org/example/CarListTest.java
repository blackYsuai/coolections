package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarListTest {

    private CarList<Car> carList;

    @BeforeEach
    void setUp() throws Exception {
        carList = new CarLinkedList<>();
        for (int i = 0; i < 100; i++) {
            carList.add(new Car("Brand" + i, i));
        }
    }

    @Test
    public void whenElement100sizeWill100() {
        assertEquals(100, carList.size());
    }

    @Test
    public void whenRemovedByIndexThenSizeMustBeDecreased() {
        Car car = carList.get(5);
        assertEquals("Brand5", car.getBrand());
        assertTrue(carList.removeAt(5));
        assertEquals(99, carList.size());
        Car car1 = carList.get(5);
        assertEquals("Brand6", car1.getBrand());
    }

    @Test
    public void whenWeFindElementReturnTrue() {
        assertEquals(100, carList.size());
        Car car = new Car("BMW", 10);
        carList.add(car);
        assertTrue(carList.contains(car));
        assertTrue(carList.contains(new Car("Brand30", 30)));
    }

    @Test
    public void whenWeDidntFindElementReturnFalse() {
        assertEquals(100, carList.size());
        Car car = new Car("BMW", 10);
        assertFalse(carList.contains(car));
        assertFalse(carList.contains(new Car("Brand300", 30)));
    }

    @Test
    public void whenRemovedByObjectThenSizeMustBeDecreased() {
        Car car = new Car("BMW", 5);
        carList.add(car);
        Car car1 = carList.get(100);
        assertEquals("BMW", car1.getBrand());
        assertEquals(101, carList.size());
        assertTrue(carList.remove(car));
        assertEquals(100, carList.size());
        car1 = carList.get(99);
        assertEquals("Brand99", car1.getBrand());
    }

    @Test
    void whenNonExistentElementRemoveThenReturFalse() {
        Car car = new Car("t", 15);
        assertFalse(carList.remove(car));
        assertEquals(100, carList.size());
    }

    @Test
    void whenListClearedThenSizeMustBe0() {
        carList.clear();
        assertEquals(0, carList.size());
    }

    @Test
    void whenIndexOutOfBoundsThenThrowException() {
        Exception exc = assertThrows(IndexOutOfBoundsException.class, () -> {
            carList.get(100);
        });
    }

    @Test
    void methodGetReturnRightValue() {
        Car car = carList.get(10);
        assertEquals("Brand10", car.getBrand());
    }

    @Test
    void insertIntoMidle() {
        Car car = new Car("BMW", 10);
        carList.add(car, 50);
        assertEquals(101, carList.size());
        Car car1 = carList.get(50);
        assertEquals("BMW", car1.getBrand());
        assertTrue(carList.removeAt(50));
        assertEquals(100, carList.size());
        assertFalse(carList.remove(car));
    }

    @Test
    void insertIntoFirstPosition() {
        Car car = new Car("BMW", 10);
        carList.add(car, 0);
        assertEquals(101, carList.size());
        Car car1 = carList.get(0);
        assertEquals("BMW", car1.getBrand());
    }

    @Test
    void insertIntoLastPosition() {
        Car car = new Car("BMW", 1);
        carList.add(car, 100);
        assertEquals(101, carList.size());
        Car carFromList = carList.get(100);
        assertEquals("BMW", carFromList.getBrand());
    }

    @Test
    void isEmpty() {
        carList.clear();
        assertEquals(0, carList.size());
        assertTrue(carList.isEmpty());
    }

    @Test
    void thereIsTwoSimpleElementsIndexFirstElement() {
        carList.add(new Car("Brand5", 5));
        assertEquals(5, carList.indexOf(new Car("Brand5", 5)));
    }

    @Test
    void thereIsTwoSimpleElementsIndexLastElement() {
        carList.add(new Car("Brand5", 5), 88);
        assertEquals(88, carList.lastIndexOf(new Car("Brand5", 5)));
    }

    @Test
    void setIntoMidle() {
        Car car = new Car("BMW", 10);
        Car carThatRemoved = carList.set(50, car);
        assertEquals(100, carList.size());
        assertEquals("Brand50", carThatRemoved.getBrand());
        Car car1 = carList.get(50);
        assertEquals("BMW", car1.getBrand());
        assertTrue(carList.removeAt(50));
        assertEquals(99, carList.size());
        assertFalse(carList.remove(car));
    }

    @Test
    void setIntoFirstPosition() {
        Car car = new Car("BMW", 10);
        Car car2 = carList.set(0, car);
        assertEquals(100, carList.size());
        Car car1 = carList.get(0);
        assertEquals("BMW", car1.getBrand());
        assertEquals("Brand0", car2.getBrand());
    }

    @Test
    void setIntoLastPosition() {
        Car car = new Car("BMW", 10);
        Car car2 = carList.set(99, car);
        assertEquals(100, carList.size());
        Car car1 = carList.get(99);
        assertEquals("BMW", car1.getBrand());
        assertEquals("Brand99", car2.getBrand());
    }
}
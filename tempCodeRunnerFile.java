
        if (!carId.equals(carQueue.peek().getCarId())) {
            throw new IllegalStateException("Car with ID " + carId + " is not at the front of the queue");
        }
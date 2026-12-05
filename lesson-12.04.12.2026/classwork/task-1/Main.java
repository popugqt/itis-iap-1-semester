public class Main {
    public static void print(String message) {
        System.out.println(message);
    }

    public static int totalPower(SmartDevice[] devices) {
        int total = 0;

        for (SmartDevice device : devices) {
            total += device.getPowerConsumption();
        }

        return total;
    }

    public static void main(String[] args) {
        SmartDevice[] devices = {
            new SmartLight("Груша", 120),
            new SmartLight("Стекляная груша", 30),
            new Sensor("Датчик #67-sigma-v2.0", 23)
        };

        print(String.format("Сразу после создания: %d Вт, яркость первой лампы %d%%", totalPower(devices), ((SmartLight) devices[0]).getBrightness()));

        for (SmartDevice device : devices) {
            if (device instanceof Switchable) {
                ((Switchable) device).turnOn();
            }
        }
        print(String.format("После включения: %d Вт; всего создано %d устройств", totalPower(devices), SmartDevice.getTotalDevices()));

        ((SmartLight) devices[1]).setBrightness();
        ((SmartLight) devices[0]).setBrightness(-10);
        print(String.format("Яркость %d%% и %d%%; мощность %d Вт", ((SmartLight) devices[0]).getBrightness(), ((SmartLight) devices[1]).getBrightness(), totalPower(devices)));

        Switchable[] switchables = {(Switchable) devices[0], (Switchable) devices[1]};
        for (Switchable switchable : switchables) {
            switchable.turnOff();
        }
        print(String.format("После выключения ламп: %d Вт", totalPower(devices)));

        for (SmartDevice device : devices) {
            if (device instanceof Sensor) {
                Sensor sensor = (Sensor) device;
                print(String.format("Порог 22 до изменения: %b", sensor.isAboveLimit(22)));
                sensor.setTemperature(20);
                print(String.format("Порог 22 после изменения: %b", sensor.isAboveLimit(22)));
            }
        }
    }
}

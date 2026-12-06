import java.util.ArrayList;
import java.util.List;

interface DeliveryStrategy {
    int calculate();
}
class NormalDelivery implements DeliveryStrategy {
    public int calculate() {
        return 300;
    }
}
class ExpressDelivery implements DeliveryStrategy {
    public int calculate() {
        return 700;
    }
}
class PickupDelivery implements DeliveryStrategy {
    public int calculate() {
        return 0;
    }
}
class DeliveryService {
    private DeliveryStrategy strategy;

    public DeliveryService(DeliveryStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DeliveryStrategy strategy) {
        this.strategy = strategy;
    }

    public void calculate() {
        System.out.println("Стоимость доставки: " + strategy.calculate());
    }
}
interface Observer {
    void update(String message);
}
class EmailNotifier implements Observer {
    public void update(String message) {
        System.out.println("Email: " + message);
    }
}
class AdminNotifier implements Observer {
    public void update(String message) {
        System.out.println("Администратор: " + message);
    }
}
class Order {
    private List<Observer> observers = new ArrayList<>();

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void create() {
        System.out.println("Заказ создан");
        notifyObservers("Создан новый заказ");
    }

    private void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
interface PlayerState {
    void play();
    void pause();
    void stop();
}

class StoppedState implements PlayerState {
    public void play() {
        System.out.println("Начинаем воспроизведение");
    }

    public void pause() {
        System.out.println("Нельзя поставить на паузу");
    }

    public void stop() {
        System.out.println("Плеер уже остановлен");
    }
}
class PlayingState implements PlayerState {
    public void play() {
        System.out.println("Музыка уже играет");
    }

    public void pause() {
        System.out.println("Музыка поставлена на паузу");
    }

    public void stop() {
        System.out.println("Музыка остановлена");
    }
}
class PausedState implements PlayerState {
    public void play() {
        System.out.println("Продолжаем воспроизведение");
    }

    public void pause() {
        System.out.println("Музыка уже на паузе");
    }

    public void stop() {
        System.out.println("Музыка остановлена");
    }
}
class Player {
    private PlayerState state = new StoppedState();

    public void setState(PlayerState state) {
        this.state = state;
    }

    public void play() {
        state.play();
    }

    public void pause() {
        state.pause();
    }

    public void stop() {
        state.stop();
    }
}
interface Command {
    void execute();
}
class SaveCommand implements Command {
    public void execute() {
        System.out.println("Документ сохранён");
    }
}
class ClearCommand implements Command {
    public void execute() {
        System.out.println("Документ очищен");
    }
}
class Editor {
    public void run(Command command) {
        command.execute();
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("1. Strategy: способы доставки");
        DeliveryService service = new DeliveryService(new NormalDelivery());
        service.calculate();
        service.setStrategy(new ExpressDelivery());
        service.calculate();
        service.setStrategy(new PickupDelivery());
        service.calculate();

        System.out.println();
        System.out.println("2. Observer: уведомления о заказе");
        Order order = new Order();
        order.subscribe(new EmailNotifier());
        order.subscribe(new AdminNotifier());
        order.create();

        System.out.println();
        System.out.println("3. State: музыкальный плеер");
        Player player = new Player();
        player.play();
        player.setState(new PlayingState());
        player.pause();
        player.setState(new PausedState());
        player.play();
        player.stop();

        System.out.println();
        System.out.println("4. Command: кнопки редактора");
        Editor editor = new Editor();
        editor.run(new SaveCommand());
        editor.run(new ClearCommand());
    }
}

package designPattern;

import java.util.ArrayList;
import java.util.List;

/*
 * 19. Observer Pattern
 *
 * When one object changes, all objects that depend on it are notified automatically.
 *  1. Create Observer interface.
 *  2. Create Subject interface.
 *  3. Implement NewsAgency.
 *  4. Register and notify observers.
 */
public class ObserverPattern {

    // Anyone who wants news updates implements this
    interface Observer {
        void update(String latestNews);
    }

    // The object being watched
    interface Subject {
        void registerObserver(Observer newsObserver);
        void removeObserver(Observer newsObserver);
        void notifyObservers();
    }

    // Concrete subject: tells every registered observer when news changes
    static class NewsAgency implements Subject {
        private final List<Observer> registeredObservers = new ArrayList<>();
        private String latestNews;

        @Override
        public void registerObserver(Observer newsObserver) {
            registeredObservers.add(newsObserver);
        }

        @Override
        public void removeObserver(Observer newsObserver) {
            registeredObservers.remove(newsObserver);
        }

        @Override
        public void notifyObservers() {
            for (Observer newsObserver : registeredObservers) {
                newsObserver.update(latestNews);
            }
        }

        // Publishing news automatically notifies everyone
        void publishNews(String news) {
            System.out.println("\nNewsAgency publishes: " + news);
            this.latestNews = news;
            notifyObservers();
        }
    }

    // Concrete observer: broadcasts whatever news it receives
    static class NewsChannel implements Observer {
        private final String channelName;

        NewsChannel(String channelName) {
            this.channelName = channelName;
        }

        @Override
        public void update(String latestNews) {
            System.out.println("  " + channelName + " broadcasting: " + latestNews);
        }
    }

    public static void main(String[] args) {
        NewsAgency newsAgency = new NewsAgency();
        Observer sunNews = new NewsChannel("Sun News");
        Observer ndtv = new NewsChannel("NDTV");
        Observer bbc = new NewsChannel("BBC");

        // Register observers
        newsAgency.registerObserver(sunNews);
        newsAgency.registerObserver(ndtv);
        newsAgency.registerObserver(bbc);
        newsAgency.publishNews("Chennai Super Kings win the final");

        // An observer that unsubscribes no longer gets updates
        newsAgency.removeObserver(ndtv);
        newsAgency.publishNews("Heavy rain expected tomorrow");
    }
}
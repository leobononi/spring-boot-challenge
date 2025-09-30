package challenge.api.springboot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootApplicationTests {

	@Test
	void contextLoads() throws InterruptedException {
		Collection<Integer> syncCollection = Collections.synchronizedCollection(new ArrayList<>());
		Collection<Integer> normalList = Collections.emptyList();
		Runnable listOperations = () -> {
			normalList.addAll(Arrays.asList(1, 2, 3, 4, 5, 6));
			syncCollection.addAll(Arrays.asList(1, 2, 3, 4, 5, 6));
		};
		
		Thread thread1 = new Thread(listOperations);
		Thread thread2 = new Thread(listOperations);
		Thread thread3 = new Thread(listOperations);
		thread1.start();
		thread2.start();
		thread3.start();
		thread3.join();
		thread1.join();
		thread2.join();
    
    	// assertThat(syncCollection.size()).isEqualTo(12);
		assertEquals(12, normalList.size());
	}

	@Test
	void syncedList() throws InterruptedException {
		List<String> syncCollection = Collections.synchronizedList(Arrays.asList("a", "b", "c"));
		List<String> uppercasedCollection = new ArrayList<>();
		
		Runnable listOperations = () -> {
			synchronized (syncCollection) {
				syncCollection.forEach((e) -> {
					uppercasedCollection.add(e.toUpperCase());
				});
			}
		};

		Thread thread1 = new Thread(listOperations);
		Thread thread2 = new Thread(listOperations);
		Thread thread3 = new Thread(listOperations);
		thread1.start();
		thread1.join();
		thread2.start();
		thread2.join();
		thread3.start();
		thread3.join();
	}


	@Test
	void threadExecution() throws InterruptedException{
		Runnable taskExecution = () -> {
			try {
				extracted();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};

		Thread test = new Thread(taskExecution);

		test.start();
		test.join();
		assertEquals(true, true);
	}


	private void extracted() throws InterruptedException {
		Thread.sleep(3000);
	}
}

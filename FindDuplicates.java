import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicates(){
  public static void main(String[] args) {
    int[] arr = {1,2,3,4,2,5,3,6};
    Set<Integer> duplicates =
      Arrays.stream(arr)
            .boxed()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet()
            .stream()
            .filter(e -> e.getValue() > 1)
            .map(Map.Entry::getKey()
            .collect(Collectors.toSet())

      System.out.println(duplicates);
  }
}

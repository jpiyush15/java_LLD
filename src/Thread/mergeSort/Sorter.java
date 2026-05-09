package Thread.mergeSort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class Sorter implements Callable<List<Integer>> {
    public List<Integer> arr;
    public ExecutorService executorService;
    public Sorter(List<Integer> arr, ExecutorService executorService) {
        this.arr = arr;
        this.executorService = executorService;
    }

    @Override
    public List<Integer> call() throws Exception {
        return sorting(arr,executorService);
    }

    private List<Integer> sorting(List<java.lang.Integer> arr, ExecutorService executorService) throws ExecutionException, InterruptedException {
        System.out.println("sort the list " + arr+" thread name is  "+ Thread.currentThread().getName());
        if(arr.size()<=1){
            return arr;
        }
        int mid = arr.size()/2;
        List<Integer> leftArr = arr.subList(0,mid);
        List<Integer> rightArr = arr.subList(mid,arr.size());

        Sorter leftArrSorter = new Sorter(leftArr, executorService);
        Sorter rightArrSorter = new Sorter(rightArr,executorService);

        Future<List<Integer>> leftArrFuture = executorService.submit(leftArrSorter);
        Future<List<Integer>> rightArrFuture = executorService.submit(rightArrSorter);

        List<Integer> leftSortedArray = leftArrFuture.get();
        List<Integer> rightSortedArray = rightArrFuture.get();

        List<Integer> sortedArray = new ArrayList<>();
        int i =0 , j=0;
        while(i<leftSortedArray.size() && j< rightSortedArray.size()){
            if(leftSortedArray.get(i)<=rightSortedArray.get(j)){
                sortedArray.add(leftSortedArray.get(i));
                i++;
            }else{
                sortedArray.add(rightSortedArray.get(j));
                j++;
            }
        }

        while(i<leftSortedArray.size()){
            sortedArray.add(leftSortedArray.get(i));
            i++;
        }
        while(j< rightSortedArray.size()){
            sortedArray.add(rightSortedArray.get(j));
            j++;
        }
        return sortedArray;
    }
}



// public class linear {
//     public static int linear(int[] a,  int key){
//         for (int i = 0; i < a.length; i++) {
//             if (a[i] == key) {
//                 return i; // Return the index if the key is found
//             }
//         }
//         return -1; // Return -1 if the key is not found
//     }public static void main(String[] args){
//         int[] a = {50, 10, 33, 40, 26};
//         int key = 40;
//         System.out.println(linear(a, key));
//     }

// }

// public class search {
//     public static int binarySearch(int[] a, int key) {
//         int l = 0;
//         int h = a.length - 1;
//         while (l <= h) {
//             int mid = (l + h) / 2;
//             if (a[mid] == key) {
//                 return mid;
//             } else if (key < a[mid]) {
//                 h = mid - 1;
//             } else {
//                 l = mid + 1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int[] a = {10, 20, 30, 40, 50};
//         int key = 45;
//         System.out.println(binarySearch(a, key));
//     }
// }
//binary search





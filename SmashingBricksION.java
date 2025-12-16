import java.util.*;
public class SmashingBricksION {
        public static List<List<Long>> smashTheBricks(int bigHits, List<Integer> newtons) {
            int n = newtons.size();

            if (bigHits == 0) {
                int totalBlows = newtons.stream().mapToInt(Integer::intValue).sum();
                List<List<Long>> result = new ArrayList<>();
                result.add(Arrays.asList((long) totalBlows));
                result.add(new ArrayList<>());
                result.add(getSmallHammerIndices(newtons));
                return result;
            }

            List<int[]> bricks = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                bricks.add(new int[]{newtons.get(i), i + 1});
            }

            bricks.sort((a, b) -> Integer.compare(b[0], a[0]));

            int minTotalBlows = Integer.MAX_VALUE;
            List<Long> bestBigHammerIndices = new ArrayList<>();
            List<Long> bestSmallHammerIndices = new ArrayList<>();

            for (int bigUsed = 0; bigUsed <= bigHits; bigUsed++) {
                List<Long> bigIndices = new ArrayList<>();
                List<Long> smallIndices = new ArrayList<>();
                int totalBlows = bigUsed;

                for (int i = 0; i < bigUsed && i < n; i++) {
                    bigIndices.add((long) bricks.get(i)[1]);
                }

                for (int i = bigUsed; i < n; i++) {
                    int newtonValue = bricks.get(i)[0];
                    int originalIndex = bricks.get(i)[1];

                    totalBlows += newtonValue;

                    smallIndices.add((long) originalIndex);
                }

                if (totalBlows < minTotalBlows) {
                    minTotalBlows = totalBlows;
                    bestBigHammerIndices = new ArrayList<>(bigIndices);
                    bestSmallHammerIndices = new ArrayList<>(smallIndices);
                }
            }

            Collections.sort(bestBigHammerIndices);
            Collections.sort(bestSmallHammerIndices);

            List<List<Long>> result = new ArrayList<>();
            result.add(Arrays.asList((long) minTotalBlows));
            result.add(bestBigHammerIndices);
            result.add(bestSmallHammerIndices);
            return result;
        }

        private static List<Long> getSmallHammerIndices(List<Integer> newtons) {
            List<Long> indices = new ArrayList<>();
            for (int i = 0; i < newtons.size(); i++) {
                indices.add((long) (i + 1));
            }
            return indices;
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            try {
                // Get number of big hits
                System.out.print("Enter the number of big hits available: ");
                int bigHits = scanner.nextInt();

                // Get number of bricks
                System.out.print("Enter the number of bricks: ");
                int numBricks = scanner.nextInt();

                // Get newton values for each brick
                List<Integer> newtons = new ArrayList<>();
                System.out.println("Enter the newton values for each brick:");
                for (int i = 0; i < numBricks; i++) {
                    System.out.print("Brick " + (i + 1) + ": ");
                    newtons.add(scanner.nextInt());
                }

                // Display input
                System.out.println("\nInput:");
                System.out.println("Big hits: " + bigHits);
                System.out.println("Newtons: " + newtons);
                System.out.println();

                // Calculate result
                List<List<Long>> result = smashTheBricks(bigHits, newtons);

                // Display result
                System.out.println("Result:");
                printResult(result);

            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid integers.");
            } finally {
                scanner.close();
            }
        }

        private static void printResult(List<List<Long>> result) {
            System.out.println("Total blows: " + result.get(0).get(0));
            System.out.println("Big hammer indices: " + result.get(1));
            System.out.println("Small hammer indices: " + result.get(2));
        }
    }




public class LibrarySorter {

    // Insertion sort by book title, A to Z.
    public static void sortByTitle(DynamicArray array) {

        for (int i = 1; i < array.size(); i++) {

            LibraryRecord key = array.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    array.get(j).getTitle()
                            .compareToIgnoreCase(
                                    key.getTitle()) > 0) {

                array.set(j + 1, array.get(j));
                j--;
            }

            array.set(j + 1, key);
        }
    }

    // Insertion sort by unique record ID.
    public static void sortById(DynamicArray array) {

        for (int i = 1; i < array.size(); i++) {

            LibraryRecord key = array.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    array.get(j).getId()
                            .compareTo(key.getId()) > 0) {

                array.set(j + 1, array.get(j));
                j--;
            }

            array.set(j + 1, key);
        }
    }

    // Binary search requires ID-sorted records.
    public static LibraryRecord binarySearchById(
            DynamicArray array, String targetId) {

        if (targetId == null) {
            return null;
        }

        int left = 0;
        int right = array.size() - 1;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            LibraryRecord record = array.get(middle);

            int comparison =
                    record.getId().compareTo(targetId);

            if (comparison == 0) {
                return record;
            }

            if (comparison < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return null;
    }
}

package hamming;
import "unicode/utf8";
import "errors";

func Distance(a, b string) (int, error) {
	diff := 0;
	if(utf8.RuneCountInString(a) == utf8.RuneCountInString(b)) {
		for i := 0; i < utf8.RuneCountInString(a); i++ {
			if(a[i] != b[i]) {
				diff++;
			}
		}
	} else {
		return 0, errors.New("strands must have equal length")
	}
	return diff, nil
}
	
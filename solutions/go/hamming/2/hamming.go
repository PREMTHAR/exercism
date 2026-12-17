package hamming;
import "unicode/utf8";
import "errors";

func Distance(a, b string) (int, error) {
	if len(a) != len(b) {
		return 0, errors.New("strands must have equal length")
	}
	
	diff := 0;

	for i := 0; i < utf8.RuneCountInString(a); i++ {
	  if a[i] != b[i] {
	    diff++;
	  }
	}
	
	return diff, nil
}
	
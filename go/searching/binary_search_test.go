package searching

import "testing"

func TestBinarySearch(t *testing.T) {
	tests := []struct {
		name   string
		nums   []int
		target int
		want   int
	}{
		{"empty", []int{}, 1, -1},
		{"single found", []int{5}, 5, 0},
		{"single missing", []int{5}, 3, -1},
		{"first", []int{1, 3, 5, 7, 9}, 1, 0},
		{"last", []int{1, 3, 5, 7, 9}, 9, 4},
		{"middle", []int{1, 3, 5, 7, 9}, 7, 3},
		{"missing", []int{1, 3, 5, 7, 9}, 4, -1},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := BinarySearch(tt.nums, tt.target); got != tt.want {
				t.Errorf("BinarySearch(%v, %d) = %d, want %d", tt.nums, tt.target, got, tt.want)
			}
		})
	}
}

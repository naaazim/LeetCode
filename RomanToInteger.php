class Solution {

    /**
     * @param String $s
     * @return Integer
     */
    function romanToInt($s) {
        $res = 0;
        $symbol = [
            "I" => 1,
            "V" => 5,
            "X" => 10,
            "L" => 50,
            "C" => 100,
            "D" => 500,
            "M" => 1000
        ];

        for ($i = 0; $i < strlen($s); $i++) {
            $current = $symbol[$s[$i]];
            $next = ($i + 1 < strlen($s)) ? $symbol[$s[$i + 1]] : 0;

            if ($current < $next) {
                $res -= $current;
            } else {
                $res += $current;
            }
        }

        return $res;
    }
}

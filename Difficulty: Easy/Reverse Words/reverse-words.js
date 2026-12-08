/**
 * @param {string} s
 * @returns {string}
 */
class Solution {
    reverseWords(s) {
        // code here
               return s.split('.').filter(word=>word!=='').reverse().join('.');

    }
}
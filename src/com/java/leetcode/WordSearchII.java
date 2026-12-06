package com.java.leetcode;

import java.util.ArrayList;
import java.util.List;

public class WordSearchII {
    class TriesNode {
        public TriesNode[] nodes;
        public String str;
        public boolean isCompleted;

        public TriesNode(String str) {
            this.isCompleted = false;
            this.str = str;
            this.nodes = new TriesNode[26];
        }
    }

        private void build(TriesNode root, String str, int i) {
            if (str.length() - 1 == i) {
                root.str = str;
                root.isCompleted = true;
                return;
            }
            int idx = str.charAt(i) - 'a';
            if (root.nodes[idx] == null) {
                root.nodes[idx] = new TriesNode("");
            }
            build(root.nodes[idx], str, i + 1);
        }

    private void search(
            TriesNode root,
            String s,
            int i,
            List<String> res,
            String temp) {

        if (i == s.length()) {
            if (!temp.isEmpty()) {
                res.add(temp);
            }
            return;
        }

        TriesNode curr = root;

        for (int j = i; j < s.length(); ++j) {

            int idx = s.charAt(j) - 'a';

            if (curr.nodes[idx] == null)
                break;

            curr = curr.nodes[idx];

            if (curr.isCompleted) {

                String newTemp = temp.isEmpty()
                        ? curr.str
                        : temp + " " + curr.str;

                search(root, s, j + 1, res, newTemp);
            }
        }
    }

        public List<String> wordBreak(String s, List<String> wordDict) {
            List<String> res = new ArrayList<>();
            TriesNode root = new TriesNode("");
            for (String str:wordDict)
                build(root, str, 0);
            search(root, s, 0, res, "");
            return res;
        }

}

<h2><a href="https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/">3964. Minimum Lights to Illuminate a Road</a></h2>
<h3>Medium</h3>
<hr>

<p>You are given an integer array <code>lights</code> of length <code>n</code>, representing positions 0 through <code>n - 1</code> on a road.</p>

<p>For each position <code>i</code>:</p>

<ul>
    <li>If <code>lights[i] = v</code>, where <code>v &gt; 0</code>, there is a working bulb at position <code>i</code> that illuminates every position from <code>max(0, i - v)</code> to <code>min(n - 1, i + v)</code>, inclusive.</li>
    <li>If <code>lights[i] = 0</code>, there is no working bulb at position <code>i</code>.</li>
</ul>

<p>A position is visible if it is illuminated by at least one working bulb.</p>

<p>You may install additional bulbs at any positions. Each additional bulb installed at position <code>j</code> illuminates positions from <code>max(0, j - 1)</code> to <code>min(n - 1, j + 1)</code>, inclusive.</p>

<p>Return the minimum number of additional bulbs required to make every position on the road visible.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> lights = [0,0,0,0]
<strong>Output:</strong> 2
<strong>Explanation:</strong>
One optimal placement is:

Install an additional bulb at position 1, illuminating positions [0, 1, 2].
Install an additional bulb at position 3, illuminating positions [2, 3].

Therefore, the minimum number of additional bulbs required is 2.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> lights = [0,0,0,2,0]
<strong>Output:</strong> 1
<strong>Explanation:</strong>
Since lights[3] = 2, the working bulb at position 3 illuminates positions [1, 2, 3, 4].

Installing an additional bulb at position 1 illuminates positions [0, 1, 2], making every position visible.

Therefore, the minimum number of additional bulbs required is 1.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
    <li><code>1 &lt;= n == lights.length &lt;= 10<sup>5</sup></code></li>
    <li><code>0 &lt;= lights[i] &lt;= n</code></li>
</ul>
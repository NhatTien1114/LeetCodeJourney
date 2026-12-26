<h2><a href="https://leetcode.com/problems/toggle-light-bulbs/">3842. Toggle Light Bulbs</a></h2>
<h3>Easy</h3>
<hr>

<p>You are given an array <code>bulbs</code> of integers between 1 and 100.</p>

<p>There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.</p>

<p>For each element <code>bulbs[i]</code> in the array <code>bulbs</code>:</p>

<ul>
    <li>If the <code>bulbs[i]</code>th light bulb is currently off, switch it on.</li>
    <li>Otherwise, switch it off.</li>
</ul>

<p>Return the list of integers denoting the light bulbs that are on in the end, sorted in ascending order. If no bulb is on, return an empty list.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> bulbs = [10,30,20,10]
<strong>Output:</strong> [20,30]
<strong>Explanation:</strong>
The bulbs[0] = 10th light bulb is currently off. We switch it on.
The bulbs[1] = 30th light bulb is currently off. We switch it on.
The bulbs[2] = 20th light bulb is currently off. We switch it on.
The bulbs[3] = 10th light bulb is currently on. We switch it off.
In the end, the 20th and the 30th light bulbs are on.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> bulbs = [100,100]
<strong>Output:</strong> []
<strong>Explanation:</strong>
The bulbs[0] = 100th light bulb is currently off. We switch it on.
The bulbs[1] = 100th light bulb is currently on. We switch it off.
In the end, no light bulb is on.
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
    <li><code>1 &lt;= bulbs.length &lt;= 100</code></li>
    <li><code>1 &lt;= bulbs[i] &lt;= 100</code></li>
</ul>
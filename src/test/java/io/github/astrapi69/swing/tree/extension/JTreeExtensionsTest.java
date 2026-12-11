/**
 * The MIT License
 *
 * Copyright (C) 2015 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.swing.tree.extension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Robot;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import javax.swing.JFrame;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * What {@link JTreeExtensions} calls the selected node is the tree's selection, and the node under
 * the mouse pointer is asked for by name (#35)
 */
class JTreeExtensionsTest
{

	private static DefaultMutableTreeNode root()
	{
		DefaultMutableTreeNode root = new DefaultMutableTreeNode("root");
		root.add(new DefaultMutableTreeNode("first"));
		root.add(new DefaultMutableTreeNode("second"));
		return root;
	}

	@Test
	@DisplayName("a tree with nothing selected has no selected node, also when it is not showing")
	void getSelectedTreeNode_isEmpty_whenNothingIsSelected()
	{
		JTree tree = new JTree(root());

		assertTrue(JTreeExtensions.getSelectedTreeNode(tree).isEmpty());
		assertTrue(JTreeExtensions.getSelectedUserObject(tree).isEmpty());
	}

	@Test
	@DisplayName("the selected node is the node the tree's selection names")
	void getSelectedTreeNode_isTheSelection()
	{
		DefaultMutableTreeNode root = root();
		DefaultMutableTreeNode second = (DefaultMutableTreeNode)root.getChildAt(1);
		JTree tree = new JTree(root);
		tree.setSelectionPath(new TreePath(second.getPath()));

		Optional<DefaultMutableTreeNode> selected = JTreeExtensions.getSelectedTreeNode(tree);

		assertSame(second, selected.orElseThrow());
		assertEquals(Optional.of("second"), JTreeExtensions.getSelectedUserObject(tree));
	}

	@Test
	@DisplayName("a tree that is not showing has no node under the pointer")
	void getTreeNodeUnderPointer_isEmpty_whenTheTreeIsNotShowing()
	{
		JTree tree = new JTree(root());

		assertTrue(JTreeExtensions.getTreeNodeUnderPointer(tree).isEmpty());
	}

	@Test
	@DisplayName("the node under the pointer is the row the pointer rests on, read in the tree's own coordinates")
	void getTreeNodeUnderPointer_isTheRowUnderThePointer() throws Exception
	{
		assumeFalse(GraphicsEnvironment.isHeadless(), "the pointer needs a display");
		DefaultMutableTreeNode root = root();
		AtomicReference<JTree> treeReference = new AtomicReference<>();
		AtomicReference<JFrame> frameReference = new AtomicReference<>();
		SwingUtilities.invokeAndWait(() -> {
			JTree tree = new JTree(root);
			JFrame frame = new JFrame("JTreeExtensionsTest");
			frame.add(tree);
			frame.setBounds(120, 140, 300, 200);
			frame.setVisible(true);
			treeReference.set(tree);
			frameReference.set(frame);
		});
		try
		{
			Robot robot = new Robot();
			robot.waitForIdle();
			AtomicReference<Point> pointerTarget = new AtomicReference<>();
			SwingUtilities.invokeAndWait(() -> {
				JTree tree = treeReference.get();
				Rectangle row = tree.getRowBounds(2);
				Point onScreen = tree.getLocationOnScreen();
				pointerTarget.set(new Point(onScreen.x + row.x + row.width / 2,
					onScreen.y + row.y + row.height / 2));
			});
			robot.mouseMove(pointerTarget.get().x, pointerTarget.get().y);
			robot.waitForIdle();
			AtomicReference<Optional<DefaultMutableTreeNode>> underPointer = new AtomicReference<>();
			SwingUtilities.invokeAndWait(() -> underPointer
				.set(JTreeExtensions.getTreeNodeUnderPointer(treeReference.get())));

			assertSame(root.getChildAt(1), underPointer.get().orElseThrow());
			assertTrue(JTreeExtensions.getSelectedTreeNode(treeReference.get()).isEmpty(),
				"the pointer selects nothing");
		}
		finally
		{
			SwingUtilities.invokeAndWait(() -> frameReference.get().dispose());
		}
	}
}

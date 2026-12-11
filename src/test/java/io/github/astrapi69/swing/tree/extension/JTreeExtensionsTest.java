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
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.IllegalComponentStateException;
import java.util.Optional;

import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * What {@link JTreeExtensions} calls the selected node (#35)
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
	@DisplayName("today: with nothing selected, a tree that is not showing makes the selected node throw")
	void getSelectedTreeNode_throws_whenNothingIsSelectedAndTheTreeIsNotShowing()
	{
		JTree tree = new JTree(root());

		assertThrows(IllegalComponentStateException.class,
			() -> JTreeExtensions.getSelectedTreeNode(tree));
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
}

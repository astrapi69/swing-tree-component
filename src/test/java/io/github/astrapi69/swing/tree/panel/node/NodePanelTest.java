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
package io.github.astrapi69.swing.tree.panel.node;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.component.model.node.NodeModel;
import io.github.astrapi69.model.BaseModel;

/**
 * Pins today's behaviour of {@link NodePanel}: name and leaf, and nothing else, are bound to the
 * model.
 */
class NodePanelTest
{

	@Test
	void nameAndLeaf_areWrittenToTheModel()
	{
		NodeModel nodeModel = NodeModel.builder().build();
		NodePanel panel = new NodePanel(BaseModel.of(nodeModel));
		panel.getTxtName().setText("node name");
		panel.getCbxLeaf().setSelected(true);
		assertEquals("node name", nodeModel.getName());
		assertTrue(nodeModel.isLeaf());
	}

	@Test
	void panel_holdsTheFourComponentsOfNameAndLeaf()
	{
		NodePanel panel = new NodePanel(BaseModel.of(NodeModel.builder().build()));
		assertEquals(4, panel.getComponentCount());
	}
}

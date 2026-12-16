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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.component.model.node.NodeModel;
import io.github.astrapi69.model.BaseModel;

/**
 * Tests {@link NodePanel}: name and leaf stay bound to the model, and the optional icon field
 * exists only for an {@link IconNodeModel} with choices.
 */
class NodePanelTest
{

	private static final String FIRST_ICON = "icons/first.png";
	private static final String SECOND_ICON = "icons/second.png";

	private static IconNodeModel newIconNodeModel(String iconPath)
	{
		IconNodeModel iconNodeModel = new IconNodeModel();
		iconNodeModel.setIconPathChoices(List.of(FIRST_ICON, SECOND_ICON));
		iconNodeModel.setIconPath(iconPath);
		return iconNodeModel;
	}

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
	void plainNodeModel_hasNoIconField()
	{
		NodePanel panel = new NodePanel(BaseModel.of(NodeModel.builder().build()));
		assertNull(panel.getCmbIconPath());
		assertNull(panel.getLblIconPath());
		assertEquals(4, panel.getComponentCount());
	}

	@Test
	void iconNodeModelWithoutChoices_hasNoIconField()
	{
		IconNodeModel iconNodeModel = new IconNodeModel();
		NodePanel panel = new NodePanel(BaseModel.of(iconNodeModel));
		assertNull(panel.getCmbIconPath());
		assertEquals(4, panel.getComponentCount());
	}

	@Test
	void iconNodeModelWithChoices_offersNoIconAndTheChoices()
	{
		NodePanel panel = new NodePanel(BaseModel.of(newIconNodeModel(null)));
		assertNotNull(panel.getCmbIconPath());
		assertEquals(6, panel.getComponentCount());
		assertEquals(3, panel.getCmbIconPath().getItemCount());
		assertEquals("", panel.getCmbIconPath().getItemAt(0));
		assertEquals(FIRST_ICON, panel.getCmbIconPath().getItemAt(1));
		assertEquals(SECOND_ICON, panel.getCmbIconPath().getItemAt(2));
		assertEquals("", panel.getCmbIconPath().getSelectedItem());
	}

	@Test
	void choosingAnIcon_writesItToTheModel_andNoIconClearsIt()
	{
		IconNodeModel iconNodeModel = newIconNodeModel(null);
		NodePanel panel = new NodePanel(BaseModel.of(iconNodeModel));
		panel.getCmbIconPath().setSelectedItem(SECOND_ICON);
		assertEquals(SECOND_ICON, iconNodeModel.getIconPath());
		panel.getCmbIconPath().setSelectedItem("");
		assertNull(iconNodeModel.getIconPath());
	}

	@Test
	void existingIconPath_isPreselected_andLeavesTheModelUnchanged()
	{
		IconNodeModel iconNodeModel = newIconNodeModel(FIRST_ICON);
		NodePanel panel = new NodePanel(BaseModel.of(iconNodeModel));
		assertEquals(FIRST_ICON, panel.getCmbIconPath().getSelectedItem());
		assertEquals(FIRST_ICON, iconNodeModel.getIconPath());
	}

	@Test
	void iconField_doesNotDisturbNameAndLeaf()
	{
		IconNodeModel iconNodeModel = newIconNodeModel(null);
		NodePanel panel = new NodePanel(BaseModel.of(iconNodeModel));
		panel.getTxtName().setText("leaf name");
		panel.getCbxLeaf().setSelected(true);
		panel.getCmbIconPath().setSelectedItem(FIRST_ICON);
		assertEquals("leaf name", iconNodeModel.getName());
		assertTrue(iconNodeModel.isLeaf());
		assertEquals(FIRST_ICON, iconNodeModel.getIconPath());
		assertFalse(iconNodeModel.getIconPathChoices().isEmpty());
	}
}

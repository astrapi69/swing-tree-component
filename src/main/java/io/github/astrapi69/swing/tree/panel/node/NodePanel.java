/**
 * The MIT License
 *
 * Copyright (C) 2021 Asterios Raptis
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

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;

import io.github.astrapi69.component.model.node.NodeModel;
import io.github.astrapi69.model.BaseModel;
import io.github.astrapi69.model.LambdaModel;
import io.github.astrapi69.model.api.IModel;
import io.github.astrapi69.swing.base.BasePanel;
import io.github.astrapi69.swing.model.component.JMCheckBox;
import io.github.astrapi69.swing.model.component.JMComboBox;
import io.github.astrapi69.swing.model.component.JMTextField;
import lombok.Getter;
import net.miginfocom.layout.AC;
import net.miginfocom.layout.CC;
import net.miginfocom.layout.LC;
import net.miginfocom.swing.MigLayout;

@Getter
public class NodePanel extends BasePanel<NodeModel>
{
	/** The entry of the icon field that stands for no icon */
	public static final String NO_ICON = "";

	JMCheckBox cbxLeaf;
	JMTextField txtName;
	JLabel lblName;
	JLabel lblLeaf;
	/** The label of the icon field, null if the model offers no icons */
	JLabel lblIconPath;
	/** The icon field, null if the model offers no icons, see {@link IconNodeModel} */
	JMComboBox<String, DefaultComboBoxModel<String>> cmbIconPath;

	public NodePanel()
	{
		this(BaseModel.of(NodeModel.builder().build()));
	}

	public NodePanel(final IModel<NodeModel> model)
	{
		super(model);
	}

	@Override
	protected void onInitializeComponents()
	{
		super.onInitializeComponents();
		lblName = new JLabel("Enter name for node:");
		txtName = new JMTextField();
		lblLeaf = new JLabel("Is leaf:");
		cbxLeaf = new JMCheckBox();

		NodeModel modelObject = getModelObject();

		txtName.setPropertyModel(LambdaModel.of(modelObject::getName, modelObject::setName));
		cbxLeaf.setPropertyModel(LambdaModel.of(modelObject::isLeaf, modelObject::setLeaf));

		if (modelObject instanceof IconNodeModel iconNodeModel && iconNodeModel.offersIcons())
		{
			lblIconPath = new JLabel("Icon:");
			cmbIconPath = newIconPathComboBox(iconNodeModel);
		}
	}

	/**
	 * Factory method for the icon field: the first entry is the empty text and stands for no icon,
	 * the others are the choices of the given model
	 *
	 * @param iconNodeModel
	 *            the model that offers the choices and takes the chosen icon path
	 * @return the new icon field
	 */
	protected JMComboBox<String, DefaultComboBoxModel<String>> newIconPathComboBox(
		final IconNodeModel iconNodeModel)
	{
		List<String> items = new ArrayList<>();
		items.add(NO_ICON);
		items.addAll(iconNodeModel.getIconPathChoices());
		IconPathEntry entry = new IconPathEntry(iconNodeModel);
		return new JMComboBox<String, DefaultComboBoxModel<String>>(items.toArray(new String[0]),
			LambdaModel.of(entry::get, entry::set));
	}

	@Override
	protected void onInitializeLayout()
	{
		super.onInitializeLayout();
		onInitializeMigLayout();
	}

	protected void onInitializeGridLayout()
	{
		GridLayout layout = new GridLayout(cmbIconPath == null ? 2 : 3, 2);
		this.setLayout(layout);

		add(lblName);
		add(txtName);
		add(lblLeaf);
		add(cbxLeaf);
		if (cmbIconPath != null)
		{
			add(lblIconPath);
			add(cmbIconPath);
		}
	}

	protected void onInitializeMigLayout()
	{
		MigLayout layout = new MigLayout(new LC().fillX().wrapAfter(2),
			new AC().align("left").gap("10").grow().fill(), new AC().fill().gap("10"));
		this.setLayout(layout);

		add(lblName);
		add(txtName, new CC().grow().width("120px"));
		add(lblLeaf, "grow");
		add(cbxLeaf, "grow");
		if (cmbIconPath != null)
		{
			add(lblIconPath, "grow");
			add(cmbIconPath, new CC().grow());
		}
	}

	/**
	 * Maps the icon path of an {@link IconNodeModel} to the entries of the icon field and back:
	 * null is the entry for no icon
	 */
	private static final class IconPathEntry
	{
		private final IconNodeModel iconNodeModel;

		IconPathEntry(final IconNodeModel iconNodeModel)
		{
			this.iconNodeModel = iconNodeModel;
		}

		String get()
		{
			return iconNodeModel.getIconPath() == null ? NO_ICON : iconNodeModel.getIconPath();
		}

		void set(final String entry)
		{
			iconNodeModel.setIconPath(entry == null || entry.isEmpty() ? null : entry);
		}
	}
}

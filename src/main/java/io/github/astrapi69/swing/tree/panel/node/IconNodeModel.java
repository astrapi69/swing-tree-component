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

import java.util.ArrayList;
import java.util.List;

import io.github.astrapi69.component.model.node.NodeModel;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

/**
 * The class {@link IconNodeModel} is a {@link NodeModel} with an optional icon: when a
 * {@link NodePanel} gets an {@link IconNodeModel} that offers at least one icon path, the panel
 * shows a field to choose one of them, and the choice is written to {@link #getIconPath()}. The
 * caller reads it back from the model object it passed in. The choices live in the model because a
 * panel initializes itself in its constructor, before it could take them as an argument.
 */
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IconNodeModel extends NodeModel
{

	/** The chosen icon path, null if no icon is chosen */
	String iconPath;

	/** The icon paths the user can choose from, empty if the panel should offer no icon field */
	List<String> iconPathChoices = new ArrayList<>();

	/**
	 * Checks if the panel has to offer an icon field for this model
	 *
	 * @return true if at least one icon path is offered
	 */
	public boolean offersIcons()
	{
		return iconPathChoices != null && !iconPathChoices.isEmpty();
	}
}

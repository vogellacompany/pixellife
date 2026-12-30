package org.eclipse.example.calc.internal.ui.swt;

import org.eclipse.example.calc.Operations;
import org.eclipse.example.calc.internal.Calculator;
import org.eclipse.example.calc.internal.TextProvider;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;

/** The calculator with an SWT user interface. */
public class CalculatorSwtUI implements TextProvider {

	private static final int COLUMNS = 4;

	private final Calculator calculator = new Calculator(this);

	private Text text;

	public Shell open(Display display) {
		Shell shell = new Shell(display);
		shell.setText(Calculator.NAME);
		shell.setLayout(new GridLayout());

		text = new Text(shell, SWT.BORDER | SWT.RIGHT);
		text.setText("0");
		text.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
		// the first digit replaces the 0
		calculator.setClearText(true);

		Composite numbers = new Composite(shell, SWT.NONE);
		numbers.setLayout(new GridLayout(COLUMNS, true));
		numbers.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		for (int i = 0; i < 10; i++) {
			createButton(numbers, String.valueOf(i));
		}
		createButton(numbers, ".");

		Group operations = new Group(shell, SWT.NONE);
		operations.setText("Operations");
		operations.setLayout(new GridLayout(Operations.INSTANCE.size(), true));
		operations.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, false));
		for (int i = 0; i < Operations.INSTANCE.size(); i++) {
			createButton(operations, Operations.INSTANCE.getOperationName(i));
		}

		shell.pack();
		shell.open();
		return shell;
	}

	private void createButton(Composite parent, String name) {
		Button button = new Button(parent, SWT.PUSH);
		button.setText(name);
		button.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		button.addListener(SWT.Selection, event -> calculator.handleButtonClick(name));
	}

	@Override
	public void setDisplayText(String newText) {
		text.setText(newText);
	}

	@Override
	public String getDisplayText() {
		return text.getText();
	}

	public static void main(String[] args) {
		Display display = new Display();
		Shell shell = new CalculatorSwtUI().open(display);
		while (!shell.isDisposed()) {
			if (!display.readAndDispatch()) {
				display.sleep();
			}
		}
		display.dispose();
	}
}

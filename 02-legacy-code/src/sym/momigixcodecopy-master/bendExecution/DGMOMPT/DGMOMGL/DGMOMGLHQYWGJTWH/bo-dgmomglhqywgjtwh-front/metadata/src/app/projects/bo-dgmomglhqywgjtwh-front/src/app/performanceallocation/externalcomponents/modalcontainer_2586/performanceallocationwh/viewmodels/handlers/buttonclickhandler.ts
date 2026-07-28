
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PerformanceAllocationWHFrmControllerService as PerformanceAllocationWHFrmControllerService1 } from '../../services/performanceallocationwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'buttonClick'
})
export class Modalcontainer2586performanceallocationwhbuttonClickHandler extends CommandHandler {
    constructor(
        public _PerformanceAllocationWHFrmControllerService1: PerformanceAllocationWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('buttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/externalDiameter}', 
                '{COMMAND~/params/wallThickness}'
                    ];
            return this.invoke(this._PerformanceAllocationWHFrmControllerService1, 'buttonClick', args, context);
        });

    }
}
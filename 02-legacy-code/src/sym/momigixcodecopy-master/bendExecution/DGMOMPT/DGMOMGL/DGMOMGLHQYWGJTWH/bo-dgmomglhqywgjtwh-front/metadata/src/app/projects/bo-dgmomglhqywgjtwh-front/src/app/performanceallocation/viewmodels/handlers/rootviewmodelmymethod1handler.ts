
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { PerformanceAllocationFrmControllerService as PerformanceAllocationFrmControllerService1 } from '../../services/performanceallocation_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmymethod1'
})
export class rootviewmodelmymethod1Handler extends CommandHandler {
    constructor(
        public _PerformanceAllocationFrmControllerService1: PerformanceAllocationFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mymethod', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/method}'
                    ];
            return this.invoke(this._PerformanceAllocationFrmControllerService1, 'mymethod', args, context);
        });

    }
}
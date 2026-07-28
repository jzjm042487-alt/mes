
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ListDataService as ListDataService1 } from '@farris/command-services';
import { GCJMSYMGCGLFormFrmControllerService as GCJMSYMGCGLFormFrmControllerService1 } from '../../services/gcjmsymgcglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmethod11'
})
export class rootviewmodelmethod11Handler extends CommandHandler {
    constructor(
        public _ListDataService1: ListDataService1,
        public _GCJMSYMGCGLFormFrmControllerService1: GCJMSYMGCGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('method1', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._GCJMSYMGCGLFormFrmControllerService1, 'method1', args, context);
        });

        this.addTask('refresh', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/loadCmdName}', 
                '{COMMAND~/params/loadCmdFrameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refresh', args, context);
        });

        this.addLink('method1', 'refresh', `1==1`);
    }
}
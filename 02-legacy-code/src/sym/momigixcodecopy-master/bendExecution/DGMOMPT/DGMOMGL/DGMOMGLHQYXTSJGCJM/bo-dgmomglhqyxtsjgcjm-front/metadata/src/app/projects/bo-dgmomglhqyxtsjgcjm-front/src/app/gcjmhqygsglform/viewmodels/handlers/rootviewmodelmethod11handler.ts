
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMHQYGSGLFormFrmControllerService as GCJMHQYGSGLFormFrmControllerService1 } from '../../services/gcjmhqygsglform_frm_controller';
import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmethod11'
})
export class rootviewmodelmethod11Handler extends CommandHandler {
    constructor(
        public _GCJMHQYGSGLFormFrmControllerService1: GCJMHQYGSGLFormFrmControllerService1,
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('method1', (context: CommandContext) => {
            const args = [
                ''
                    ];
            return this.invoke(this._GCJMHQYGSGLFormFrmControllerService1, 'method1', args, context);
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
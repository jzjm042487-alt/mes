
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

import { Modalcontainer8015wtqdfkwh104BasicFormViewmodel } from './basicformviewmodel';

import { Modalcontainer8015wtqdfkwh104PicturebeforeComponentViewmodel } from './picturebeforecomponentviewmodel';

import { Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel } from './pictureaftermf83componentviewmodel';

@Injectable()
export class Modalcontainer8015wtqdfkwh104RootViewmodel extends ViewModel {
    public bindingPath = '/';
    public dom = {};
    public childViewModels = {
        'Modalcontainer8015wtqdfkwh104BasicFormViewmodel' : 'basicFormViewmodel',
        'Modalcontainer8015wtqdfkwh104PicturebeforeComponentViewmodel' : 'picturebeforeComponentViewmodel',
        'Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel' : 'pictureafterMf83ComponentViewmodel'
    }
    public basicFormViewmodel: Modalcontainer8015wtqdfkwh104BasicFormViewmodel;
    public picturebeforeComponentViewmodel: Modalcontainer8015wtqdfkwh104PicturebeforeComponentViewmodel;
    public pictureafterMf83ComponentViewmodel: Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel;
    @NgCommand({
        name: 'Load1',
        params: {
            action: '{UISTATE~/#{root-component}/action}'
        },
        paramDescriptions: {
            action: { type: 'string' }
        }
    })
    public Load1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndAdd1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public LoadAndAdd1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndView1',
        params: {
            id: '{UISTATE~/#{root-component}/id}',
            transitionAction: 'Cancel',
            transitionActionParamName: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            transitionAction: { type: 'string' },
            transitionActionParamName: { type: 'string' }
        }
    })
    public LoadAndView1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'LoadAndEdit1',
        params: {
            id: '{UISTATE~/#{root-component}/id}',
            transitionAction: 'Edit',
            transitionActionParamName: ''
        },
        paramDescriptions: {
            id: { type: 'string' },
            transitionAction: { type: 'string' },
            transitionActionParamName: { type: 'string' }
        }
    })
    public LoadAndEdit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Add1',
        params: {
            transitionAction: 'Create'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public Add1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Edit1',
        params: {
            transitionAction: 'Edit'
        },
        paramDescriptions: {
            transitionAction: { type: '' }
        }
    })
    public Edit1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'WHSave1',
        params: {
            transitionAction: 'Cancel',
            successMsg: ''
        },
        paramDescriptions: {
            transitionAction: { type: 'string' },
            successMsg: { type: '' }
        }
    })
    public WHSave1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'Cancel1',
        params: {
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public Cancel1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangeItem1',
        params: {
            id: '{DATA~/#{root-component}/id}',
            type: 'prev',
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            id: { type: 'string' },
            type: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public ChangeItem1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'ChangeItem2',
        params: {
            id: '{DATA~/#{root-component}/id}',
            type: 'next',
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            id: { type: 'string' },
            type: { type: 'string' },
            transitionAction: { type: 'string' }
        }
    })
    public ChangeItem2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'submitWithBizDefKey1',
        params: {
            dataId: '{DATA~/#{basic-form-component}/id}',
            bizDefKey: '26669d53-7544-4a99-991c-a966889397c1',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public submitWithBizDefKey1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'cancelSubmitWithDataId1',
        params: {
            dataId: '{DATA~/#{basic-form-component}/id}',
            bizDefKey: '26669d53-7544-4a99-991c-a966889397c1',
            action: ''
        },
        paramDescriptions: {
            dataId: { type: 'string' },
            bizDefKey: { type: 'string' },
            action: { type: 'string' }
        }
    })
    public cancelSubmitWithDataId1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelUploadAndBatchAddRows1',
        params: {
            attachmentInfoFieldPath: 'pictureBefores/fileInfo',
            rootDirId: 'default-root',
            subDirName: '',
            fileType: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            subDirName: { type: 'string' },
            fileType: { type: 'string' }
        }
    })
    public rootviewmodelUploadAndBatchAddRows1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelPreviewByAttachmentInfoFieldPath1',
        params: {
            attachmentInfoFieldPath: 'pictureAfters/fileInfo',
            rootDirId: 'default-root',
            ids: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            ids: { type: '' }
        }
    })
    public rootviewmodelPreviewByAttachmentInfoFieldPath1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelPreviewByAttachmentInfoFieldPath2',
        params: {
            attachmentInfoFieldPath: 'pictureAfters/fileInfo',
            rootDirId: 'default-root',
            ids: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            ids: { type: '' }
        }
    })
    public rootviewmodelPreviewByAttachmentInfoFieldPath2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelUploadAndBatchAddRows2',
        params: {
            attachmentInfoFieldPath: 'pictureAfters/fileInfo',
            rootDirId: 'default-root',
            subDirName: '',
            fileType: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            subDirName: { type: 'string' },
            fileType: { type: 'string' }
        }
    })
    public rootviewmodelUploadAndBatchAddRows2(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelUploadAndBatchAddRows3',
        params: {
            attachmentInfoFieldPath: 'pictureAfters/fileInfo',
            rootDirId: 'default-root',
            subDirName: '',
            fileType: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            subDirName: { type: 'string' },
            fileType: { type: 'string' }
        }
    })
    public rootviewmodelUploadAndBatchAddRows3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootviewmodelPreviewByAttachmentInfoFieldPath3',
        params: {
            attachmentInfoFieldPath: 'pictureBefores/fileInfo',
            rootDirId: 'default-root',
            ids: ''
        },
        paramDescriptions: {
            attachmentInfoFieldPath: { type: 'string' },
            rootDirId: { type: 'string' },
            ids: { type: '' }
        }
    })
    public rootviewmodelPreviewByAttachmentInfoFieldPath3(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'componentOnInit',
        params: {
        }
    })
    public componentOnInit(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'toolBarItemClick',
        params: {
            rectificationMeasures: '{DATA~/#{root-component}/rectificationMeasures}',
            handlingSituation: '{DATA~/#{root-component}/handlingSituation}',
            pictureafter: '#{pictureafter-mf83-component}'
        },
        paramDescriptions: {
            rectificationMeasures: { type: 'any' },
            handlingSituation: { type: 'any' },
            pictureafter: { type: 'any' }
        }
    })
    public toolBarItemClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'rootSaveAndClose1',
        params: {
            transitionAction: 'Cancel'
        },
        paramDescriptions: {
            transitionAction: { type: 'string' }
        }
    })
    public rootSaveAndClose1(commandParam?: any): Observable<any> { return; }

}
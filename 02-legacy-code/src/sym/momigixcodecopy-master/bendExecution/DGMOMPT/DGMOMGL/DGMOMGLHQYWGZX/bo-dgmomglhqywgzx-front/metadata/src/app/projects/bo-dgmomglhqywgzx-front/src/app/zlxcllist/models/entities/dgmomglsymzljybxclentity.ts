
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMZLJYBXCLMXEntity } from './dgmomglsymzljybxclmxentity';
import { BillState4c40Entity } from './billstate4c40entity';
import { ProcessInstance4a86Entity } from './processinstance4a86entity';
import { AdministrativeInfo041bEntity } from './administrativeinfo041bentity';

@NgEntity({
    originalCode: "DGMOMGLSYMZLJYBXCL",
    nodeCode: "dgmomglsymzljybxcls",
    allowEmpty: true
})
export class DGMOMGLSYMZLJYBXCLEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomTitle',
        dataField: 'momTitle',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTitle',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momTitle: string;

    @NgField({
        originalDataField: 'MomModelSort',
        dataField: 'momModelSort',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomModelSort',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momModelSort: string;

    @NgList({
        dataField: 'dgmomglsymzljybxclmxs',
        originalDataField: '',
        type: DGMOMGLSYMZLJYBXCLMXEntity

    })

    dgmomglsymzljybxclmxs: EntityList<DGMOMGLSYMZLJYBXCLMXEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillState4c40Entity
    })
    billStatus: BillState4c40Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance4a86Entity
    })
    processInstance: ProcessInstance4a86Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo041bEntity
    })
    momCreateEdit: AdministrativeInfo041bEntity;
}
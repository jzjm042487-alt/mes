
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo7d16Entity } from './administrativeinfo7d16entity';

@NgEntity({
    originalCode: "DGMOMGLSYMYDDZB",
    nodeCode: "dgmomglsymyddzbs",
    allowEmpty: true
})
export class DGMOMGLSYMYDDZBEntity extends Entity {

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
        originalDataField: 'MomPartNo',
        dataField: 'momPartNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartNo: string;

    @NgField({
        originalDataField: 'MomMaterial',
        dataField: 'momMaterial',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momMaterial: string;

    @NgField({
        originalDataField: 'MomMcscz1',
        dataField: 'momMcscz1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMcscz1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momMcscz1: string;

    @NgField({
        originalDataField: 'MomMcpjz1',
        dataField: 'momMcpjz1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMcpjz1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momMcpjz1: string;

    @NgField({
        originalDataField: 'MomCorrectedValue',
        dataField: 'momCorrectedValue',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCorrectedValue',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCorrectedValue: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomMcscz2',
        dataField: 'momMcscz2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMcscz2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momMcscz2: string;

    @NgField({
        originalDataField: 'MomMcpjz2',
        dataField: 'momMcpjz2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMcpjz2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momMcpjz2: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo7d16Entity
    })
    momCreateEdit: AdministrativeInfo7d16Entity;
}
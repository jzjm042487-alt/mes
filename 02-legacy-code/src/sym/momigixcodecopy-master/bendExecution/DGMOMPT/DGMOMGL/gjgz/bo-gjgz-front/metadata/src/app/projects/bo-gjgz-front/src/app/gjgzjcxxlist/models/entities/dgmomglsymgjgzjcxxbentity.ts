
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo5f01Entity } from './administrativeinfo5f01entity';

@NgEntity({
    originalCode: "DGMOMGLSYMGJGZJCXXB",
    nodeCode: "dgmomglsymgjgzjcxxbs",
    allowEmpty: true
})
export class DGMOMGLSYMGJGZJCXXBEntity extends Entity {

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
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialName: string;

    @NgField({
        originalDataField: 'MomMaterialType',
        dataField: 'momMaterialType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialType: string;

    @NgField({
        originalDataField: 'MomModelNumber',
        dataField: 'momModelNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomModelNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momModelNumber: string;

    @NgField({
        originalDataField: 'MomSpecification',
        dataField: 'momSpecification',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecification',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momSpecification: string;

    @NgField({
        originalDataField: 'MomType',
        dataField: 'momType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momType: string;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momUnit: string;

    @NgField({
        originalDataField: 'MomRemark',
        dataField: 'momRemark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRemark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momRemark: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomTypeNew',
        dataField: 'momTypeNew',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomTypeNew',
    })
    momTypeNew: any;

    @NgField({
        originalDataField: 'MomWorkShopId',
        dataField: 'momWorkShopId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWorkShopId: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo5f01Entity
    })
    momCreateEdit: AdministrativeInfo5f01Entity;
}